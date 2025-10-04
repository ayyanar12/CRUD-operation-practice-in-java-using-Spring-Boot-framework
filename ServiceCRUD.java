package com.example.lombokProblem.Service;

import com.example.lombokProblem.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ServiceCRUD {
    List<Student> studentsList=new ArrayList<>(
            Arrays.asList(new Student(1,"ayyanar","java"),
            new Student(2,"mani","ai"))
    );

    public List<Student> getStudentList(){
        return studentsList;

    }
    public Student getParticularStudent(int rollno){
        int index=0;
        boolean flag=true;
        for(int i=0;i<studentsList.size();i++){
            if(studentsList.get(i).getRollno()==rollno){
                index=i;
                flag=false;
                break;
            }
        }
        if(flag){
            return null;
        }

        return studentsList.get(index);

    }

    public void postStudent(Student student){
        studentsList.add(student);
    }

    public String putStudent(Student student){
        int index=0;
        boolean flag=true;
        for(int i=0;i<studentsList.size();i++)
        {
            if(studentsList.get(i).getRollno()==student.getRollno()){
                index=i;
                flag=false;
                break;
            }
        }
        if(flag){
            return "this student is not there";
        }
        studentsList.set(index,student);
        return "succfully modified";
    }

    public String deleteStudent(int rollno) {
        int index=0;
        boolean flag=true;
        for(int i=0;i<studentsList.size();i++)
        {
            if(studentsList.get(i).getRollno()==rollno){
                index=i;
                flag=false;
                break;
            }
        }
        if(flag){
            return "this student is not there";
        }
        studentsList.remove(index);
        return "successfully deleted";

    }
}
