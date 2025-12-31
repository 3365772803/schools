package com.example.schoolsystem.mapper;

import com.example.schoolsystem.entity.Department;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartmentMapper {

    @Select("SELECT * FROM department")
    List<Department> findAll();

    @Select("SELECT * FROM department WHERE id = #{id}")
    Department findById(Integer id);

    @Insert("INSERT INTO department(department_name, building, major, dean) " +
            "VALUES(#{departmentName}, #{building}, #{major}, #{dean})")
    void insert(Department department);

    @Update("UPDATE department SET " +
            "department_name = #{departmentName}, " +
            "building = #{building}, " +
            "major = #{major}, " +
            "dean = #{dean} " +
            "WHERE id = #{id}")
    void update(Department department);

    @Delete("DELETE FROM department WHERE id = #{id}")
    void deleteById(Integer id);
}