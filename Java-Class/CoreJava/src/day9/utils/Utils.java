package day9.utils;
import java.util.ArrayList;
import java.util.List;

import day9.exceptions.DuplicatePRNException;
import day9.student.*;
	
public class Utils {
	
	List<Student> students;
	
	Utils(){
		this.students=new ArrayList<>();
	}
	
	public void addStudent(Student s) throws DuplicatePRNException {
		boolean duplicate=false;
		for (Student st: students) {
			if (st.equals(s)){
				duplicate=true;
			}
		}
		if (duplicate){
			throw new DuplicatePRNException("Student with record exists");
		}
		else {
			this.students.add(s);
		}
	}
	public void displayAllStudents(){
		students.toString();
		for (Student s:students) {
			s.toString();
		}
	}
	public void updateName(String PRN,String name){
		for (Student s:students) {
			if (s.getPrn().equals(PRN)) {
				s.setName(name);
			}
		}
	}
	public void updateCourse(String PRN, String course){
		for (Student s:students) {
			if (s.getPrn().equals(PRN)) {
				s.setCourse(course.toUpperCase());
			}
		}
	}
	public void updateMarks(String PRN, double marks){
		for (Student s:students) {
			if (s.getPrn().equals(PRN)) {
				s.setMarks(marks);
			}
		}
	}
}
