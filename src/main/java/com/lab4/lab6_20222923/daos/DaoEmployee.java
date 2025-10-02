package com.lab4.lab6_20222923.daos;

import com.lab4.lab6_20222923.beans.Employees;

import java.sql.*;
import java.util.ArrayList;

public class DaoEmployee {
    public ArrayList<Employees> obtenerListaEmpleados(){
        ArrayList<Employees> empleados = new ArrayList<>();

        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();

            String sql = "select e.employee_id as ID, " +
                    "concat(e.first_name,' ',e.last_name) as nombre, " +
                    "        e.email as email, " +
                    "        e.phone_number as phone, " +
                    "        e.hire_date as hire, " +
                    "        e.job_id as jobId, " +
                    "        e.salary as salary, " +
                    "        e.commission_pct as commission, " +
                    "        e.manager_id as managerId, " +
                    "        e.department_id as departmentId " +
                    "from employees e";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Employees em = new Employees();
                em.setEmployee_id(rs.getInt(1));
                em.setFullNameEmployee(rs.getString(2));
                em.setEmail(rs.getString(3));
                em.setPhone(rs.getString(4));
                em.setHire_date(rs.getString(5));
                em.setJob_id(rs.getString(6));
                em.setSalary(rs.getDouble(7));
                em.setCommission_pct(rs.getDouble(8));
                em.setManager_id(rs.getInt(9));
                em.setDepartment_id(rs.getInt(10));


                empleados.add(em);
            }


        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return empleados;
    }

    public String getEmployeePorId(int id){
        String nombre;
        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn = DriverManager.getConnection(url, user, pass)){
                String sql = "select concat(e.first_name,' ',e.last_name) as nombre from employees where e.employee_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)){
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        nombre = rs.getString(1);

                    }
                }


            }

        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return nombre;
    }


    public void editarEmployee(String last, String email, String hire, int id){
        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn = DriverManager.getConnection(url, user, pass)){

                String sql = "update employees set e.last_name = ?, " +
                        "e.email = ?, " +
                        "        e.hire_date = ? " +
                        "where e.employee_id = ? " +
                        "from employees e ";
                try (PreparedStatement ps = conn.prepareStatement(sql)){
                    ps.setString(1,last);
                    ps.setString(2,email);
                    ps.setString(3,hire);
                    ps.setInt(4,id);
                }


            }

        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }


    }
    public void deleteEmployee(String idDelete){
        try {
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);) {
                String sql = "DELETE FROM employees WHERE employee_id = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, idDelete);
                    pstmt.executeUpdate();
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

    }

}
