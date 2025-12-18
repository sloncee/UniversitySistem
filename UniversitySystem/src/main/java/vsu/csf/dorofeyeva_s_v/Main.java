package vsu.csf.dorofeyeva_s_v;

import vsu.csf.dorofeyeva_s_v.model.*;

import java.util.Calendar;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система ===\n");

        University university = new University("Воронежский Государственный Университет");

        Faculty faculty = new Faculty("Факультет компьютерных наук");
        university.addFaculty(faculty);

        Dean dean = new Dean(1001, "Иванов Иван Иванович", "dean@vsu.ru");
        faculty.setDean(dean);

        Institute institute = new Institute("Кафедра программной инженерии",
                "Университетская пл. 1, корп. 2, ауд. 301");
        faculty.addInstitute(institute);

        ResearchAssociate researcher = new ResearchAssociate(1002, "Петров Петр Петрович",
                "petrov@vsu.ru", "Искусственный интеллект");
        researcher.addInstitute(institute);

        Lecturer lecturer = new Lecturer(1003, "Сидорова Анна Сергеевна",
                "sidorova@vsu.ru", "Базы данных");
        lecturer.addInstitute(institute);

        AdministrativeEmployee admin = new AdministrativeEmployee(1004, "Кузнецов Алексей",
                "admin@vsu.ru");

        Course course = new Course(101, "Программирование на Java", 72.0f);
        lecturer.addCourse(course);

        Calendar calendar = Calendar.getInstance();
        Date startDate = calendar.getTime();

        calendar.add(Calendar.MONTH, 6);
        Date endDate = calendar.getTime();

        Project project = new Project("Разработка учебного портала", startDate, endDate);

        Participation participation = new Participation(project, researcher, 120);

        System.out.println(university.getUniversityInfo());
        System.out.println(faculty.getFacultyInfo());
        System.out.println(institute.getInstituteInfo());
        System.out.println();

        System.out.println("Сотрудники:");
        System.out.println(dean.getEmployeeInfo());
        System.out.println(researcher.getEmployeeInfo());
        System.out.println(lecturer.getEmployeeInfo());
        System.out.println(admin.getEmployeeInfo());
        System.out.println();

        System.out.println("Курсы и проекты:");
        System.out.println(course.getCourseInfo());
        System.out.println(project.getProjectInfo());
        System.out.println(participation.getParticipationInfo());

        System.out.println("\n=== Демонстрация завершена ===");
    }
}