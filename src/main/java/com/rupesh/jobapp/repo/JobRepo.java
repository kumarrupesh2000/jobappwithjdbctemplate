package com.rupesh.jobapp.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.rupesh.jobapp.model.Jobs;

// import org.springframework.data.jpa.repository.JpaRepository;

 
@Repository
public class JobRepo{
    
    private JdbcTemplate db;

    public JdbcTemplate getDb() {
        return db;
    }
    @Autowired
    public void setDb(JdbcTemplate db) {
        this.db = db;
    }
    public List<Jobs> findAll() {

        String sql="select * from jobs";
        RowMapper<Jobs>rowMapper=new RowMapper<Jobs>() {

            @Override
            public Jobs mapRow(ResultSet rs, int rowNum) throws SQLException {
                Jobs job = new Jobs();
                job.setJobId(rs.getInt("job_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setJobDescription(rs.getString("job_description"));
                job.setJobLocation(rs.getString("job_location"));
                job.setExperience(rs.getString("experience"));
                job.setSkills(Arrays.asList(rs.getString("skills").split(",")));
                return job;

                
                 
            }
           
        };
        List<Jobs>jobs=db.query(sql,rowMapper);
        return jobs;
       
       
       

        
       
       
    }
    public void save(Jobs job) {
        
       String sql = "INSERT INTO jobs VALUES (?, ?, ?, ?, ?, ?)";

       db.update(sql, job.getJobId(), job.getJobTitle(),
        job.getJobDescription(), job.getJobLocation(),
        job.getExperience(),String.join(",",job.getSkills()));
        System.out.println("Added Successfully");
         
    }
    public Object findById(int jobId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }
    public void deleteById(int jobId) {
        String sql="Delete from jobs where job_id=?";
        db.update(sql,jobId);
    }
    public void saveAll(List<Jobs> jobs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }
    public void updateJob(int job_id, Jobs job) {
         
        String sql="UPDATE jobs SET job_title=? WHERE job_id=?";

        db.update(sql,job.getJobTitle(),job.getJobId());
    }

    



    

    





    

    // This interface will automatically provide CRUD operations for Jobs entity

}
