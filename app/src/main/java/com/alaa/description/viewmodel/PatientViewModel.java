package com.alaa.description.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alaa.description.models.Appointment;
import com.alaa.description.models.Doctor;
import com.alaa.description.models.NotificationItem;
import com.alaa.description.models.Review;
import com.alaa.description.repository.PatientRepository;
import java.util.List;

public class PatientViewModel extends ViewModel {

    private final PatientRepository repository = new PatientRepository();

    private final MutableLiveData<Doctor> selectedDoctor = new MutableLiveData<>();
    private final MutableLiveData<Appointment> selectedAppointment = new MutableLiveData<>();
    private final MutableLiveData<String> selectedSpecialtyFilter = new MutableLiveData<>("الكل");

    // مسودة بيانات الحجز المؤقتة قبل التأكيد
    private String draftDate;
    private String draftTime;
    private String draftReason;

    // 1. جلب القوائم من المستودع (Firestore)
    public LiveData<List<Doctor>> getDoctors() {
        return repository.getDoctors();
    }

    public LiveData<List<Appointment>> getAppointments() {
        return repository.getAppointments();
    }

    public LiveData<List<NotificationItem>> getNotifications() {
        return repository.getNotifications();
    }

    public LiveData<List<Review>> getReviewsForDoctor(String doctorId) {
        return repository.getReviewsForDoctor(doctorId);
    }

    // 2. إدارة الطبيب المختار
    public void selectDoctor(Doctor doctor) {
        selectedDoctor.setValue(doctor);
    }

    public LiveData<Doctor> getSelectedDoctor() {
        return selectedDoctor;
    }

    // 3. إدارة الموعد المختار
    public void selectAppointment(Appointment appointment) {
        selectedAppointment.setValue(appointment);
    }

    public LiveData<Appointment> getSelectedAppointment() {
        return selectedAppointment;
    }

    // 4. إدارة فلترة التخصص
    public void setSelectedSpecialtyFilter(String specialty) {
        selectedSpecialtyFilter.setValue(specialty);
    }

    public LiveData<String> getSelectedSpecialtyFilter() {
        return selectedSpecialtyFilter;
    }

    // 5. إدارة بيانات مسودة الحجز وتنفيذ الحجز
    public void setBookingDraft(String date, String time, String reason) {
        this.draftDate = date;
        this.draftTime = time;
        this.draftReason = reason;
    }

    public String getDraftDate() { return draftDate; }
    public String getDraftTime() { return draftTime; }
    public String getDraftReason() { return draftReason; }

    public void confirmBooking(String patientId, String patientName) {
        Doctor doc = selectedDoctor.getValue();
        if (doc == null) return;

        Appointment appointment = new Appointment();
        appointment.setDoctorId(doc.getId());
        appointment.setDoctorName(doc.getName());
        appointment.setDoctorSpecialty(doc.getSpecialty());
        appointment.setClinicAddress(doc.getClinicAddress());
        appointment.setPatientId(patientId);
        appointment.setPatientName(patientName);
        appointment.setDate(draftDate);
        appointment.setTime(draftTime);
        appointment.setVisitReason(draftReason);
        appointment.setStatus("Pending");
        appointment.setDoctorNotes("");
        appointment.setConsultationFee(doc.getConsultationFee());
        appointment.setRated(false);

        repository.bookAppointment(appointment);
    }

    public void cancelAppointment(String appointmentId) {
        repository.cancelAppointment(appointmentId);
    }

    public void submitReview(Review review, String appointmentId) {
        repository.addReview(review, appointmentId);
    }

    public void markAllNotificationsRead() {
        repository.markAllNotificationsRead();
    }
}