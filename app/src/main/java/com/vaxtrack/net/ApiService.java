package com.vaxtrack.net;

import com.vaxtrack.models.Doctor;
import com.vaxtrack.models.Parent;
import com.vaxtrack.net.dto.*;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest body);

    @POST("auth/register/parent")
    Call<RegistrationResponse> registerParent(@Body ParentDto body);

    @POST("auth/register/clinic")
    Call<ClinicRegistrationResponse> registerClinic(@Body ClinicDto body);

    @POST("api/children")
    Call<ChildResponse> addChild(@Body ChildDto body);

    @GET("api/children")
    Call<List<ChildResponse>> getChildren();

    @POST("api/bookings")
    Call<VaccineBookingResponse> createBooking(@Body VaccineBookingDto body);

    @GET("api/bookings")
    Call<List<VaccineBookingResponse>> getMyBookings();

    @POST("api/doctors")
    Call<DoctorResponse> addDoctor(@Body DoctorDto body);

    @GET("api/doctors")
    Call<List<DoctorResponse>> getDoctors();

    @PUT("clinic/bookings/assign-doctor")
    Call<SimpleMessage> assignBooking(@Body AssignDoctorRequest body);

    // ✅ Fixed endpoint for parent details
    @GET("api/parents/{id}")
    Call<Parent> getParentById(@Path("id") Long parentId);

    // ✅ Fixed endpoint for doctor details
    @GET("api/doctors/{id}")
    Call<com.vaxtrack.models.DoctorResponse> getDoctorById(@Path("id") Long doctorId);
    @GET("api/doctors/bookings")
    Call<List<VaccineBooking>> getDoctorBookings();
}
