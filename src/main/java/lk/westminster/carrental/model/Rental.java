package lk.westminster.carrental.model;

import java.time.LocalDate;

public class Rental {

    private Long id;
    private Customer customer;
    private Vehicle vehicle;
    private Branch pickupBranch;
    private Branch returnBranch;
    private LocalDate startDate;
    private LocalDate endDate;
    private long startMileage;
    private Long returnMileage;
    private double totalCost;

    public Rental() {
    }

    public Rental(Long id, Customer customer, Vehicle vehicle, Branch pickupBranch, Branch returnBranch,
                  LocalDate startDate, LocalDate endDate, long startMileage, Long returnMileage, double totalCost) {
        this.id = id;
        this.customer = customer;
        this.vehicle = vehicle;
        this.pickupBranch = pickupBranch;
        this.returnBranch = returnBranch;
        this.startDate = startDate;
        this.endDate = endDate;
        this.startMileage = startMileage;
        this.returnMileage = returnMileage;
        this.totalCost = totalCost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Branch getPickupBranch() {
        return pickupBranch;
    }

    public void setPickupBranch(Branch pickupBranch) {
        this.pickupBranch = pickupBranch;
    }

    public Branch getReturnBranch() {
        return returnBranch;
    }

    public void setReturnBranch(Branch returnBranch) {
        this.returnBranch = returnBranch;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public long getStartMileage() {
        return startMileage;
    }

    public void setStartMileage(long startMileage) {
        this.startMileage = startMileage;
    }

    public Long getReturnMileage() {
        return returnMileage;
    }

    public void setReturnMileage(Long returnMileage) {
        this.returnMileage = returnMileage;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}
