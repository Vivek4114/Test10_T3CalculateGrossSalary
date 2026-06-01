package com.nit.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

	Integer id;
	String name;
	double basicSalary;
	double hra;
	double da;
	double grossSalary;

}
