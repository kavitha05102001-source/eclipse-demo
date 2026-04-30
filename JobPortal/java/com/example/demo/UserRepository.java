package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;

	public interface UserRepository extends JpaRepository<User, Long> {
		public interface JobRepository extends JpaRepository<Job, Long> {
			
		}
		public interface ApplicationRepository extends JpaRepository<Application, Long> {
			
		}

	}
	


