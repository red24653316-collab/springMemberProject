package org.cloud.emp.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.cloud.emp.dto.EmpDto;

@Mapper
public interface EmpMapper {

	List<EmpDto> selectEmpList();
	void insertEmp(EmpDto empDto);
	EmpDto selectEmpDetail(int empno);
	void updateEmp(EmpDto empDto);
	void deleteEmp(int empno);
}
