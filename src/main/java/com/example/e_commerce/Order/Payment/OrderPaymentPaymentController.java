//package com.example.e_commerce.Order.Payment;
//
//import com.example.aluta_online_seat_reservation_system.Staff.Staff;
//import com.example.aluta_online_seat_reservation_system.Student.Student;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//import org.json.JSONException;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/orderPayment/")
//@RequiredArgsConstructor
//public class OrderPaymentPaymentController {
//
//    private final OrderPaymentService orderPaymentService;
//
//    @PostMapping("pay/{bookingId}")
//    public ResponseEntity<String> pay(@PathVariable("bookingId") Integer bookingId,
//                                      HttpServletRequest request
//                      ) throws JSONException, JsonProcessingException {
//        return orderPaymentService.pay(bookingId, request);
//    }
//
//    @GetMapping("verify/{reference}")
//    public ResponseEntity<String> verifyPayment(@PathVariable("reference") String reference) throws JSONException {
//        return orderPaymentService.verifyPayment(reference);
//    }
//
//    @PostMapping("paystack-webhook")
//    public ResponseEntity<String> handleWebhook(@RequestBody String payload) throws JSONException {
//        return orderPaymentService.handleWebhook(payload);
//    }
//
//    @GetMapping("viewPaymentDetails/{reference}")
//    public OrderPayment viewPaymentDetails(@PathVariable("reference") String reference){
//        return orderPaymentService.viewPaymentDetails(reference);
//    }
//
////    @GetMapping("viewStudentPayments/{student}")
////    public List<OrderPayment> findStudentPayments(@PathVariable("student")
////                                                        Student student){
////        return orderPaymentService.findStudentPayments(student);
////    }
//
//    @GetMapping("viewStaffPayments/{staff}")
//    public List<OrderPayment> findStaffPayments(@PathVariable("staff")
//                                                  Staff staff){
//        return orderPaymentService.findStaffPayments(staff);
//    }
//
//    @DeleteMapping("deletePayment/{id}")
//    public void deletePaymentById(@PathVariable("id") Long id,
//                                  HttpServletRequest httpServletRequest){
//        orderPaymentService.deletePaymentById(id, httpServletRequest);
//    }
//
//    @GetMapping("findAllPayments")
//    public List<OrderPayment> findAllPayments(){
//        return orderPaymentService.findAllPayments();
//    }
//
//
//}
