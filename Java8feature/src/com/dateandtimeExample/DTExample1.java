package com.dateandtimeExample;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DTExample1 {
	public static void main(String[] args) {
		
		//LocalDate
		//By deafualt format yyyy-mm-dd
		LocalDate aaj=LocalDate.now();
		System.out.println(aaj);
	
//		System.out.println(aaj.plusDays(1000));//present plus
//		System.out.println(aaj.plusMonths(10));
//		System.out.println(aaj.plusWeeks(200));
//		System.out.println(aaj.plusYears(500));
		
		
//		System.out.println(aaj.minusDays(1200));//future
//		System.out.println(aaj.minusMonths(200));
//		System.out.println(aaj.minusYears(20));
		
//		LocalDate randomDate=LocalDate.of(2000, 8, 25);
//		System.out.println(randomDate);
//		System.out.println(r+andomDate.isLeapYear());//leaf year or not
		
//		LocalDate randomDate=LocalDate.of(-123, 8, 25);
//	    System.out.println(randomDate.getEra());
		
//		System.out.println(aaj.getDayOfMonth());
//		System.out.println(aaj.getDayOfYear());
//		System.out.println(aaj.getMonthValue());
//		System.out.println(aaj.getYear());
//		System.out.println(aaj.getDayOfWeek());
//		System.out.println(aaj.getMonth());
//		System.out.println(aaj.getEra());
		
		
		//LocalTime
		//hh-time-sec-nanos
		LocalTime abhi=LocalTime.now();
		System.out.println(abhi);
		
//		System.out.println(abhi.plusHours(10));	
//		System.out.println(abhi.plusSeconds(12345));
//		System.out.println(abhi.plusMinutes(23));
//		
//		System.out.println(abhi.minusHours(3));
//		System.out.println(abhi.minusMinutes(123));
		
//		System.out.println(abhi.getHour());
//		System.out.println(abhi.getMinute());
//		System.out.println(abhi.getNano());
		
//		LocalTime waqt=LocalTime.of(23,45 ,30 );
//		System.out.println(waqt);
		
		
		//LocalDateTime
		
//		LocalDateTime idt=LocalDateTime.now();
//		System.out.println(idt);
//		System.out.println(idt.plusHours(10));//minus,get also allow
//		
//		LocalDateTime rdt=LocalDateTime.of(2050, 11, 8, 07, 11, 50);
//		System.out.println(rdt);
		
			
		//Formatting Date&Time to String and vice versa
		//localdatetime to string
//		LocalDateTime iodt=LocalDateTime.now();
//		String dt=iodt.toString();
//		dt=dt.replace('T', ' ');
//		System.out.println(dt);
		
		
		//String to LocalDate
//		String din="22-08-2003";
//		DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy");
//		//mm-minutes,MM-month
//		LocalDate tareek=LocalDate.parse(din,format);
//		System.out.println(tareek);
		
		
		//String to localTime
//		String waqt="03:30:30";
//		DateTimeFormatter format=DateTimeFormatter.ofPattern("HH:mm:ss");
//		LocalTime tm=LocalTime.parse(waqt, format);
//		System.out.println(tm);
		
		
		//String to LocalDateTime
//		String dandt="31-12-2025  11:55:45";
//		DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy  HH:mm:ss");
//		LocalDateTime tm=LocalDateTime.parse(dandt,format);
//		System.out.println(tm);
		
		
		
		//ZoneSpecific
//		ZonedDateTime zn=ZonedDateTime.now();
//		System.out.println(zn);
//		System.out.println(zn.getZone());
		
		ZoneId india=ZoneId.of("Asia/Calcutta");
		System.out.println(india);
		
		LocalTime it=LocalTime.now(india);
		System.out.println(it);
		
		
		ZoneId ny=ZoneId.of("America/New_York");
		System.out.println(ny);
		
		LocalTime at=LocalTime.now(ny);
		System.out.println(at);
		
		ZoneId japan=ZoneId.of("Asia/Tokyo");
		System.out.println(japan);
		
		LocalTime jt=LocalTime.now(japan);
		System.out.println(jt);
		
		System.out.println(jt.isAfter(it));
		
		
		
		}

}
