package in.sp.main.service;

import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;
import in.sp.main.util.ExcelHelper;

@Service
public class StudentService {

	private StudentRepository repo;

	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}
	// post data

	public Student save(Student student) {
		return repo.save(student);
	}

	// Upload Excel
	public void uploadExcel(MultipartFile file) {

		try {

			if (file.isEmpty()) {
				throw new RuntimeException("File is empty");
			}

			InputStream is = file.getInputStream();
			List<Student> students = ExcelHelper.excelToStudents(is);

			System.out.println("Total records: " + students.size()); // debug

			repo.saveAll(students);

		} catch (Exception e) {
			e.printStackTrace(); // ⭐ REAL ERROR yahi dikhega
			throw new RuntimeException("Upload failed: " + e.getMessage());
		}
	}

	// Get all
	public List<Student> getAll() {
		return repo.findAll();
	}

	// Get by ID
	public Student getById(Long id) {
		return repo.findById(id).orElseThrow();
	}

	// Update
	public Student update(Long id, Student student) {
		Student s = getById(id);
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setPhonenumber(student.getPhonenumber());
		s.setCountry(student.getCountry());
		s.setCity(student.getCity());
		s.setPincode(student.getPincode());
		s.setStreet(student.getStreet());

		return repo.save(s);
	}

	// Delete
	public void delete(Long id) {
		repo.deleteById(id);
	}
}