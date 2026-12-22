package com.example.demo;
public class SmsService implements NotificationService{
@Override
public void sendNotification(){
System.out.println("SMS notification sent");
}
}
