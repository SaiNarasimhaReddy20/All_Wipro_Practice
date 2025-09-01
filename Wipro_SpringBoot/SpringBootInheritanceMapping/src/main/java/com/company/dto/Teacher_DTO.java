package com.company.dto;

import java.util.List;
import java.util.stream.Collectors;

public record Teacher_DTO(Long Id, String name , String city)
{
	public List<Teacher_DTO> allTeacher_DTO()
	{
			return (List<Teacher_DTO>) teacher.findAllTeachers().stream()
					.map(s-> new Teacher_DTO(s.getId(),
							s.getName(),
							s.getAddress().getCity()))
						.collect(Collectors.toList());
	}
	
}