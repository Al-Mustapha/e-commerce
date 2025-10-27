//package com.example.e_commerce.Order.Payment;
//
//import com.example.aluta_online_seat_reservation_system.Authentication.BookingPaymentStatus;
//import com.example.aluta_online_seat_reservation_system.Authentication.JwtUtils;
//import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
//import com.example.aluta_online_seat_reservation_system.Booking.Booking.BookingRepository;
//import com.example.aluta_online_seat_reservation_system.Staff.Staff;
//import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
//import com.example.aluta_online_seat_reservation_system.Student.Student;
//import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//import org.json.JSONException;
//import org.json.JSONObject;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Objects;
//
//
//@Service
//@RequiredArgsConstructor
//public class OrderPaymentService {
//
//    private final OrderPaymentRepository orderPaymentRepository;
//    private RestTemplate restTemplate = new RestTemplate();
//
//    private final BookingRepository bookingRepository;
//
//    private final StudentRepository studentRepository;
//
//    private final StaffRepository staffRepository;
//
//    private final JwtUtils jwtUtils;
//
//    @Value("${paystack.secretKey}")
//    private String key;
//
//    public ResponseEntity<String> pay(Integer bookingId, HttpServletRequest request) throws JSONException, JsonProcessingException {
//        String url = "https://api.paystack.co/transaction/initialize";
//        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.setBearerAuth(key);
//        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
//
//        Booking booking =
//                bookingRepository.findById(bookingId).get();
//
//        String header  = request.getHeader("authorization");
//        String token = header.substring(7);
//        String username = jwtUtils.extractUsername(token);
//
//        Student student =
//                studentRepository.findByUsername(username);
//
//        Staff staff =
//                staffRepository.findByUsername(username);
//
//        OrderPayment orderPayment =
//                new OrderPayment();
//        orderPayment.setAmount(200);
//        if (!Objects.isNull(student)) {
//            orderPayment.setEmail(student.getEmail());
//            orderPayment.addStudent(student);
//        }
//        if (!Objects.isNull(staff)) {
//            orderPayment.setEmail(staff.getEmail());
//            orderPayment.addStaff(staff);
//        }
//
//        orderPayment.setName("Bus Booking");
//
//        HttpEntity<OrderPayment> entity = new HttpEntity<>(orderPayment, httpHeaders);
//         ResponseEntity<String> responseEntity = restTemplate.exchange(
//           url,
//           HttpMethod.POST,
//           entity,
//           String.class
//         );
//         JSONObject jsonObject = new JSONObject(responseEntity.getBody());
//        orderPayment.setReference(jsonObject.getJSONObject("data").getString("reference"));
//        orderPayment.setStatus(BookingPaymentStatus.Not_paid);
//        orderPayment.setPaymentDate(LocalDate.now());
//        orderPayment.setPaymentTime(LocalDateTime.now());
//        orderPaymentRepository.save(orderPayment);
//
//        booking.addPayment(orderPayment);
//        bookingRepository.save(booking);
//
//         if (responseEntity.getStatusCode() == HttpStatus.OK){
//             return ResponseEntity.ok(responseEntity.getBody());
//         }
//         else {
//             return new ResponseEntity<String>("Payment initialization failed", HttpStatus.INTERNAL_SERVER_ERROR);
//         }
//    }
//
//    public ResponseEntity<String> verifyPayment(String reference) throws JSONException {
//        String url = "https://api.paystack.co/transaction/verify";
//        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.setBearerAuth(key);
//        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
//
//        OrderPayment orderPayment =
//                orderPaymentRepository.findByReference(reference);
//
//        String verifyPayment = "https://api.paystack.co/transaction/verify/" + reference;
//        ResponseEntity<String> verifyResponse =
//                restTemplate.exchange(
//                        verifyPayment,
//                        HttpMethod.GET,
//                        entity,
//                        String.class
//                );
//        JSONObject jsonObject = new JSONObject(verifyResponse.getBody());
//        String status = jsonObject.getJSONObject("data").getString("status");
//        if (verifyResponse.getStatusCode() == HttpStatus.OK){
//
//            return ResponseEntity.ok(verifyResponse.getBody());
//        }
//        else {
//            return ResponseEntity.internalServerError().body("Payment verification failed");
//        }
//
//    }
//
//    public ResponseEntity<String> handleWebhook(String payload) throws JSONException {
//        JSONObject jsonObject = new JSONObject(payload);
//
//        String status = jsonObject.getJSONObject("data").getString("status");
//        if (status.equalsIgnoreCase("success")){
//            OrderPayment orderPayment =
//                    orderPaymentRepository.findByReference(
//                            jsonObject.getJSONObject("data").getString("reference"));
//            orderPayment.setStatus(BookingPaymentStatus.Paid);
//            orderPaymentRepository.save(orderPayment);
//        }
//
//        System.out.println(payload);
//        return ResponseEntity.ok(payload);
//    }
//
//    public OrderPayment viewPaymentDetails(String reference) {
//        return orderPaymentRepository.findByReference(reference);
//    }
//
//    public List<OrderPayment> findStudentPayments(Student student) {
//        return orderPaymentRepository.findBookingPaymentsByStudents(student);
//    }
//
//    public List<OrderPayment> findStaffPayments(Staff staff) {
//        return orderPaymentRepository.findBookingPaymentsByStaff(staff);
//    }
//
//    public void deletePaymentById(Long id, HttpServletRequest httpServletRequest) {
//
//        OrderPayment orderPayment =
//                orderPaymentRepository.findById(id).get();
//
//        String header  = httpServletRequest.getHeader("authorization");
//        String token = header.substring(7);
//        String username = jwtUtils.extractUsername(token);
//
//        Student student =
//                studentRepository.findByUsername(username);
//        Staff staff =
//                staffRepository.findByUsername(username);
//
//        Booking booking =
//                bookingRepository.findBookingsByPayments(orderPayment);
//
//        orderPayment.removeStudent(student);
//        orderPayment.removeStaff(staff);
//        booking.removePayment(orderPayment);
//        bookingRepository.save(booking);
//        orderPaymentRepository.save(orderPayment);
//        orderPaymentRepository.delete(orderPayment);
//    }
//
//    public List<OrderPayment> findAllPayments() {
//        return orderPaymentRepository.findAll();
//    }
//}
