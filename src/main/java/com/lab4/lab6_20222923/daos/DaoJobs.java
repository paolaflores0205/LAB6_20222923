package com.lab4.lab6_20222923.daos;

import com.lab4.lab6_20222923.beans.Jobs;

import java.sql.*;
import java.util.ArrayList;

public class DaoJobs {
    public ArrayList<Jobs> obtenerListaJobs(){
        ArrayList<Jobs> jobsLista = new ArrayList<>();

        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();

            String sql = "SELECT * FROM jobs;";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Jobs job = new Jobs();
                job.setJob_id(rs.getString(1));
                job.setJob_title(rs.getString(2));
                job.setMin_salary(rs.getInt(3));
                job.setMax_salary(rs.getInt(4));
                jobsLista.add(job);
            }


        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return jobsLista;
    }

    public void añadirNuevoPuesto(String jobId, String jobTitle, int minSalary, int maxSalary ){

        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn = DriverManager.getConnection(url, user, pass)){

                String sql = "INSERT INTO jobs (job_id,job_title,min_salary,max_salary) " +
                        "VALUES (?,?,?,?)";
                try(PreparedStatement pstmt = conn.prepareStatement(sql)){
                    pstmt.setString(1, jobId);
                    pstmt.setString(2, jobTitle);
                    pstmt.setInt(3, minSalary);
                    pstmt.setInt(4, maxSalary);
                    pstmt.executeUpdate();


            }

        }catch (SQLException e){
            e.printStackTrace();
        }

    }


    public String getJobPorId(int idJob){
        String puesto;
        try{
            String user = "root";
            String pass = "12345678";
            String url = "jdbc:mysql://localhost:3306/hr";

            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn = DriverManager.getConnection(url, user, pass)){
                String sql="select jobs.job_title from jobs where jobs.job_id=?"
;               try (PreparedStatement ps = conn.prepareStatement(sql)){
                    ps.setInt(1,idJob );
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        puesto = rs.getString(1);
                    }
                }


            }

        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return puesto;
    }


    }



}
