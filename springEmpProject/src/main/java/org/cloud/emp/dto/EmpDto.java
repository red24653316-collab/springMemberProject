package org.cloud.emp.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class EmpDto {

	private int empno;
	private String ename;
	private String job;
	private int mgr;
	private LocalDate hiredate;
	private int sal;
	private int comm;
	private int deptno;
}
