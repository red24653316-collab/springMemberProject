package org.cloud.emp.service;

import java.util.List;

import org.cloud.emp.dto.EmpDto;

public interface EmpService {
	List<EmpDto> selectEmpList();
	void insertEmp(EmpDto empDto);
	EmpDto selectEmpDetail(int empno);
	void updateEmp(EmpDto empDto);
	void deleteEmp(int empno);
}
