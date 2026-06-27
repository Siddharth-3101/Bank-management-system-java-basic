package com.wipro.bank.main;
import java.util.*;

import com.wipro.bank.service.BankService;

public class TestBank {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your tenure:");
		int tenure=sc.nextInt();
		System.out.println("Enter your principal:");
		float principal=sc.nextInt();
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println("Enter your gender:");
        String gender=sc.next();
        BankService bs=new BankService();
        bs.calculate(principal, tenure, age, gender);
        sc.close();
	}

}
