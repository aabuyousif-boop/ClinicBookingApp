package com.alaa.description.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.alaa.description.models.Appointment;
import com.alaa.description.models.Doctor;
import com.alaa.description.models.NotificationItem;
import com.alaa.description.models.Review;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class PatientRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    private final MutableLiveData<List<Doctor>> doctorsLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<Appointment>> appointmentsLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<NotificationItem>> notificationsLiveData = new MutableLiveData<>();

    public PatientRepository() {
        listenToDoctors();
        listenToAppointments();
        listenToNotifications();
    }

    private void listenToDoctors() {
        db.collection("doctors").addSnapshotListener((value, error) -> {
            if (error != null || value == null) return;
            if (value.isEmpty()) {
                seedInitialDoctors();
            } else {
                List<Doctor> list = new ArrayList<>();
                for (DocumentSnapshot doc : value.getDocuments()) {
                    Doctor doctor = doc.toObject(Doctor.class);
                    if (doctor != null) list.add(doctor);
                }
                doctorsLiveData.setValue(list);
            }
        });
    }

    private void seedInitialDoctors() {
        List<Doctor> initialDoctors = Arrays.asList(
                new Doctor("doc_1", "د. سارة خالد", "طب الأسنان",
                        "استشارية طب وجراحة الفم والأسنان وزراعة الأسنان التجميلية بخبرة تتجاوز 10 سنوات.",
                        "رام الله - مركز الشفاء الطبي - الطابق 3",
                        "السبت - الخميس: 09:00 ص - 04:00 م",
                        4.9, 10, 150.0, "",
                        Arrays.asList("09:30 ص", "10:30 ص", "11:30 ص", "01:00 م", "02:30 م", "03:30 م")),
                new Doctor("doc_2", "د. أحمد المنصور", "طب الأطفال",
                        "أخصائي طب الأطفال وحديثي الولادة ومتابعة النمو والتطعيمات.",
                        "نابلس - مجمع الأمل الطبي - الطابق 2",
                        "الأحد - الخميس: 10:00 ص - 05:00 م",
                        4.8, 12, 120.0, "",
                        Arrays.asList("10:00 ص", "11:00 ص", "12:30 م", "02:00 م", "04:00 م")),
                new Doctor("doc_3", "د. ليلى عواد", "الجلدية والتجميل",
                        "أخصائية الأمراض الجلدية والعلاج بالليزر والعناية بالبشرة.",
                        "الخليل - برج السلام الطبي - الطابق 4",
                        "السبت - الأربعاء: 09:00 ص - 03:00 م",
                        4.7, 8, 180.0, "",
                        Arrays.asList("09:00 ص", "10:30 ص", "12:00 م", "01:30 م")),
                new Doctor("doc_4", "د. طارق النجار", "القلب والأوعية",
                        "استشاري أمراض القلب والشرايين وتخطيط القلب والإيكو.",
                        "بيت لحم - المستشفى التخصصي - عيادة 12",
                        "الأحد - الأربعاء: 08:30 ص - 02:30 م",
                        4.9, 15, 200.0, "",
                        Arrays.asList("09:00 ص", "10:00 ص", "11:30 ص", "01:00 م"))
        );
        for (Doctor d : initialDoctors) {
            db.collection("doctors").document(d.getId()).set(d);
        }
    }

    private void listenToAppointments() {
        db.collection("appointments").addSnapshotListener((value, error) -> {
            if (error != null || value == null) return;
            List<Appointment> list = new ArrayList<>();
            for (DocumentSnapshot doc : value.getDocuments()) {
                Appointment app = doc.toObject(Appointment.class);
                if (app != null) list.add(app);
            }
            appointmentsLiveData.setValue(list);
        });
    }

    private void listenToNotifications() {
        db.collection("notifications").addSnapshotListener((value, error) -> {
            if (error != null || value == null) return;
            List<NotificationItem> list = new ArrayList<>();
            for (DocumentSnapshot doc : value.getDocuments()) {
                NotificationItem item = doc.toObject(NotificationItem.class);
                if (item != null) list.add(item);
            }
            notificationsLiveData.setValue(list);
        });
    }

    public LiveData<List<Doctor>> getDoctors() {
        return doctorsLiveData;
    }

    public LiveData<List<Appointment>> getAppointments() {
        return appointmentsLiveData;
    }

    public LiveData<List<Review>> getReviewsForDoctor(String doctorId) {
        MutableLiveData<List<Review>> reviewsLiveData = new MutableLiveData<>();
        db.collection("reviews").whereEqualTo("doctorId", doctorId)
                .addSnapshotListener((value, error) -> {
                    if (error != null || value == null) return;
                    List<Review> list = new ArrayList<>();
                    for (DocumentSnapshot doc : value.getDocuments()) {
                        Review r = doc.toObject(Review.class);
                        if (r != null) list.add(r);
                    }
                    reviewsLiveData.setValue(list);
                });
        return reviewsLiveData;
    }

    public LiveData<List<NotificationItem>> getNotifications() {
        return notificationsLiveData;
    }

    public void bookAppointment(Appointment appointment) {
        String id = "APT-" + System.currentTimeMillis() % 100000;
        appointment.setId(id);
        appointment.setStatus("Pending");
        db.collection("appointments").document(id).set(appointment);

        String notifId = UUID.randomUUID().toString();
        NotificationItem notif = new NotificationItem(
                notifId, appointment.getPatientId(),
                "تم إرسال طلب الحجز",
                "تم إرسال طلب موعدك مع " + appointment.getDoctorName() + " بتاريخ " + appointment.getDate(),
                "الآن", false
        );
        db.collection("notifications").document(notifId).set(notif);
    }

    public void cancelAppointment(String appointmentId) {
        db.collection("appointments").document(appointmentId).update("status", "Cancelled");
    }

    public void addReview(Review review, String appointmentId) {
        String id = UUID.randomUUID().toString();
        review.setId(id);
        db.collection("reviews").document(id).set(review);
        db.collection("appointments").document(appointmentId).update("rated", true);
    }

    public void markAllNotificationsRead() {
        List<NotificationItem> current = notificationsLiveData.getValue();
        if (current == null) return;
        for (NotificationItem item : current) {
            if (!item.isRead()) {
                db.collection("notifications").document(item.getId()).update("read", true);
            }
        }
    }
}