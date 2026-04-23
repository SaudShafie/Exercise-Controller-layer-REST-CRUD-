package org.example.exrestcrudq2.Controller;

import org.example.exrestcrudq2.ApiResponse.ApiResponse;
import org.example.exrestcrudq2.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/bank-management")
public class BankManagementController {
    ArrayList<Customer> customers = new ArrayList<>();
    @GetMapping("/get-customers")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }
    @PostMapping("/add-customer")
    public ApiResponse addCustomers(@RequestBody Customer customer){
        customers.add(customer);
        return new ApiResponse("Done");
    }
    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer(@PathVariable int id,@RequestBody Customer customer){
        boolean isDone=false;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId()==id){
                customers.set(i,customer);
                isDone=true;
                break;
            }
        }
        if (!isDone){
            return new ApiResponse("Customer not found");
        }
        return new ApiResponse("Done updating");
    }
    @DeleteMapping("/delete-customer/{id}")
    public ApiResponse deleteCustomer(@PathVariable int id){
        boolean isDone=false;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId()==id){
                customers.remove(i);
                isDone=true;
                break;
            }
        }
        if (!isDone){
            return new ApiResponse("Customer not found");
        }
        return new ApiResponse("Done Deleting");

    }
    @PutMapping("/deposit/{id}/{amount}")
    public ApiResponse deposit(@PathVariable int id ,@PathVariable double amount){

        boolean isDone=false;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId()==id){
                customers.get(i).setBalance(customers.get(i).getBalance()+amount);
                isDone=true;
                break;
            }
        }
        if (!isDone){
            return new ApiResponse("Customer not found");
        }
        return new ApiResponse("Done depositing");
    }
    @PutMapping("/withdraw/{id}/{amount}")
    public ApiResponse withdraw(@PathVariable int id , @PathVariable double amount){

        boolean isDone=false;
        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getId()==id){
                if(customers.get(i).getBalance()-amount<0)return new ApiResponse("insufficient balance");
                customers.get(i).setBalance(customers.get(i).getBalance()-amount);
                isDone=true;
                break;
            }
        }
        if (!isDone){
            return new ApiResponse("Customer not found");
        }
        return new ApiResponse("Done withdrawing");
    }

}
