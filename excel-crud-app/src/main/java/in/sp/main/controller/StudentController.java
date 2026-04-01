package in.sp.main.controller;

import java.io.ByteArrayOutputStream;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entity.Student;
import in.sp.main.service.StudentService;
import in.sp.main.util.ExcelHelper;

@RestController
@RequestMapping("/students")
public class StudentController {

	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@PostMapping
	public Student create(@RequestBody Student student) {
		return service.save(student);
	}

	// Upload Excel
	@PostMapping("/upload")
	public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
		service.uploadExcel(file);
		return ResponseEntity.ok("Uploaded Successfully");
	}

	// Get all
	@GetMapping
	public List<Student> getAll() {
		return service.getAll();
	}

	// Get by ID
	@GetMapping("/{id}")
	public Student getById(@PathVariable Long id) {
		return service.getById(id);
	}

	// Update
	@PutMapping("/{id}")
	public Student update(@PathVariable Long id, @RequestBody Student student) {
		return service.update(id, student);
	}

	// Delete
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "Deleted";
	}

	// Download Excel
	@GetMapping("/download")
	public ResponseEntity<byte[]> download() {
		try {
			List<Student> list = service.getAll();

			ByteArrayOutputStream out = new ByteArrayOutputStream();
			ExcelHelper.studentsToExcel(list).write(out);

			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students.xlsx")
					.contentType(MediaType.APPLICATION_OCTET_STREAM).body(out.toByteArray());

		} catch (Exception e) {
			throw new RuntimeException("Download failed");
		}
	}
}