package in.co.rays.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestStudentBean {
	
	public static void main(String[] args) {
		StudentBean bean1=new StudentBean(1, "Kashvi", 90, 85, 95);
		StudentBean bean2=new StudentBean(3, "Saloni", 95, 80, 90);
		StudentBean bean3=new StudentBean(2, "Hitanshi", 70, 85, 85);
		StudentBean bean4=new StudentBean(5, "Kirti", 85, 90, 92);
		StudentBean bean5=new StudentBean(4, "Esha", 85, 80, 98);
		
		List<StudentBean> list=new ArrayList<>();
		list.add(bean1);
		list.add(bean2);
		list.add(bean5);
		list.add(bean3);
		list.add(bean4);
		
		for(StudentBean b:list){
			System.out.println(b);
		}
		System.out.println("----------");
		Collections.sort(list);
		
		for(StudentBean b:list){
			System.out.println(b);
		}
	}

}
