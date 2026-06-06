package com.mycompany.flashsalemanager_oop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class FlashSaleManagement {

    private ArrayList<FlashSaleEvent> events = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public ArrayList<FlashSaleEvent> getEvents() {
        return this.events;
    }

    // ================= INPUT DATETIME =================
    public LocalDateTime inputDateTime(String title) {
        while (true) {
            try {
                System.out.println("\n" + title);
                System.out.print("Date (DD/MM/YYYY): ");
                String date = this.sc.nextLine();
                System.out.print("Time (HH:MM): ");
                String time = this.sc.nextLine();

                return LocalDateTime.parse(date + " " + time, this.formatter);
            } catch (Exception e) {
                System.out.println("Invalid format!");
            }
        }
    }

    // ================= CREATE EVENT =================
    public void addFlashSale(ProductManagement productManagement) {
        System.out.print("Event ID: ");
        String id = this.sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Event ID cannot be empty!");
            return;
        }

        if (this.findEventById(id) != null) {
            System.out.println("Duplicate Event ID!");
            return;
        }

        System.out.print("Event Name: ");
        String name = this.sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Event name cannot be empty!");
            return;
        }

        LocalDateTime start = this.inputDateTime("Start Time");
        LocalDateTime end = this.inputDateTime("End Time");

        if (!end.isAfter(start)) {
            System.out.println("End time must be after start time!");
            return;
        }

        FlashSaleEvent.Status status;
        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(start)) {
            status = FlashSaleEvent.Status.UPCOMING;
        } else if (now.isAfter(end)) {
            status = FlashSaleEvent.Status.ENDED;
        } else {
            status = FlashSaleEvent.Status.ACTIVE;
        }

        FlashSaleEvent event = new FlashSaleEvent(id, name, start, end, status);
        this.events.add(event);
        System.out.println("Flash sale event created successfully!");
    }

    // ================= ADD PRODUCT TO EVENT =================
    public void addProductToEvent(ProductManagement productManagement) {
        System.out.print("Event ID: ");
        String eventId = this.sc.nextLine().trim();

        FlashSaleEvent event = this.findEventById(eventId);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        if (event.getStatus() == FlashSaleEvent.Status.ENDED) {
            System.out.println("Cannot add items to ENDED event!");
            return;
        }

        System.out.print("Product ID: ");
        String productId = this.sc.nextLine().trim();

        Product product = productManagement.findProductById(productId);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        // CHECK DUPLICATE PRODUCT
        for (FlashSaleItem item : event.getItems()) {
            if (item.getProductId().equalsIgnoreCase(productId)) {
                System.out.println("Product already exists in this event!");
                return;
            }
        }

        double discountedPrice;
        try {
            System.out.print("Discounted Price: ");
            discountedPrice = Double.parseDouble(this.sc.nextLine().replace(",", "").trim());
            if (discountedPrice <= 0) {
                System.out.println("Price must be greater than 0!");
                return;
            }
            if (discountedPrice > product.getBasePrice()) {
                System.out.println("Discount price cannot exceed base price!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid discounted price!");
            return;
        }

        int limitedQty;
        try {
            System.out.print("Limited Quantity: ");
            limitedQty = Integer.parseInt(this.sc.nextLine().trim());
            if (limitedQty <= 0) {
                System.out.println("Quantity must be greater than 0!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid quantity!");
            return;
        }

        FlashSaleItem item = new FlashSaleItem(productId, discountedPrice, limitedQty);
        event.getItems().add(item);
        System.out.println("Flash sale item added. soldQty: 0 / limitedQty: " + limitedQty);
    }

    // ================= VIEW EVENTS =================
    public void showAllEvents() {
        if (this.events.isEmpty()) {
            System.out.println("No events.");
            return;
        }

        for (FlashSaleEvent event : this.events) {
            System.out.println("\n================================================");
            System.out.println("Event ID   : " + event.getEventId());
            System.out.println("Name       : " + event.getEventName());
            System.out.println("Start      : " + event.getStartTime().format(this.formatter));
            System.out.println("End        : " + event.getEndTime().format(this.formatter));
            System.out.println("Status     : " + event.getStatus());
            System.out.println("-------------------------");
            System.out.println("Items in Event:");
            if (event.getItems().isEmpty()) {
                System.out.println("   No items.");
            } else {
                for (FlashSaleItem item : event.getItems()) {
                    System.out.printf("   - Product ID: %-10s | Promo Price: %,-10.0f | Sold/Limit: %d/%d%n",
                            item.getProductId(), item.getDiscountedPrice(), item.getSoldQty(), item.getLimitedQty());
                }
            }
        }
    }

    // ================= SEARCH ITEMS =================
    public void searchItems() {
        System.out.print("Enter Item ID (Product ID) to search in all events: ");
        String id = this.sc.nextLine().trim();

        boolean found = false;
        for (FlashSaleEvent event : this.events) {
            for (FlashSaleItem item : event.getItems()) {
                if (item.getProductId().equalsIgnoreCase(id)) {
                    System.out.println("\nFound in Event: " + event.getEventName() + " (" + event.getEventId() + ")");
                    System.out.println("Promo Price: " + String.format("%,.0f", item.getDiscountedPrice()));
                    System.out.println("Limit Qty  : " + item.getLimitedQty());
                    System.out.println("Sold Qty   : " + item.getSoldQty());
                    System.out.println("Status     : " + event.getStatus());
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Item not found in any Flash Sale Event!");
        }
    }

    // ================= UPDATE STATUS =================
    public void updateStatus() {
        System.out.print("Event ID: ");
        String id = this.sc.nextLine().trim();

        FlashSaleEvent event = this.findEventById(id);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        FlashSaleEvent.Status current = event.getStatus();
        System.out.println("Current status: " + current);

        System.out.println("Select new status:");
        System.out.println("1. UPCOMING");
        System.out.println("2. ACTIVE");
        System.out.println("3. ENDED");
        System.out.print("Choose: ");

        int choice;
        try {
            choice = Integer.parseInt(this.sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid input!");
            return;
        }

        FlashSaleEvent.Status next;
        switch (choice) {
            case 1:
                next = FlashSaleEvent.Status.UPCOMING;
                break;
            case 2:
                next = FlashSaleEvent.Status.ACTIVE;
                break;
            case 3:
                next = FlashSaleEvent.Status.ENDED;
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        // ONLY FORWARD
        if ((current == FlashSaleEvent.Status.UPCOMING && next == FlashSaleEvent.Status.ENDED)
                || (current == FlashSaleEvent.Status.ACTIVE && next == FlashSaleEvent.Status.UPCOMING)
                || (current == FlashSaleEvent.Status.ENDED && next != FlashSaleEvent.Status.ENDED)) {
            System.out.println("Invalid status transition!");
            return;
        }

        event.setStatus(next);
        System.out.println("Event status updated!");
    }

    // ================= FIND EVENT =================
    public FlashSaleEvent findEventById(String id) {
        for (FlashSaleEvent e : this.events) {
            if (e.getEventId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }
}