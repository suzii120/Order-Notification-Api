package com.example.demo;
public class  OrderService{
NotificationService notification;
public OrderService(NotificationService notification){
this.notification = notification; 
}
public void placeOrder(){
System.out.println("Order placed");
notification.sendNotification();

 }
}
