package com.service;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.List;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.entity.Book;
import com.repository.BookRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class BookService {

	private BookRepository repo;

	private JavaMailSender sender;

	public BookService(BookRepository repo, JavaMailSender sender) {
		super();
		this.repo = repo;
		this.sender = sender;
	}

	public Book insert(Book book) {
		return repo.save(book);
	}

	public List<Book> insertAll(List<Book> book) {

		return repo.saveAll(book);
	}

	public Book get(int id) {
		return repo.findById(id).orElse(null);
	}

	public List<Book> getAll() {
		return repo.findAll();
	}

	public int delete(int id) {
		Book byId = repo.findById(id).orElse(null);
		if (byId != null) {
			repo.deleteById(id);
			return 1;

		}

		return 0;

	}

	public int deleteAll() {
		List<Book> all = repo.findAll();
		if (!all.isEmpty()) {
			repo.deleteAll();
			return 1;
		}
		return 0;
	}

	@Async
	public void dispatchMail(String title, String content) throws MessagingException, UnsupportedEncodingException {
//		SimpleMailMessage msg = new SimpleMailMessage();
//		msg.setFrom("boradeganu9898@gmail.com");
//		msg.setTo("ingolekaushal22@gmail.com");
//
//		msg.setSubject(title);
//		msg.setText(content);

		MimeMessage mimeMessage = sender.createMimeMessage();

		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

		helper.addAttachment("Textfile", new File("C:/Users/ganub/OneDrive/Desktop/BATCH58.txt"));

		helper.addTo("TO", "from");

		helper.setSubject(title);
		helper.setText(content);

		sender.send(mimeMessage);
	}
}
