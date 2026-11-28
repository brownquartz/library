package com.learning2.library.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.learning2.library.entity.Book;
import com.learning2.library.entity.BookInventory;
import com.learning2.library.entity.Loan;
import com.learning2.library.entity.Member;
import com.learning2.library.entity.MemberAccount;
import com.learning2.library.repository.BookInventoryRepository;
import com.learning2.library.repository.BookRepository;
import com.learning2.library.repository.LoanRepository;
import com.learning2.library.repository.MemberAccountRepository;
import com.learning2.library.repository.MemberRepository;

@Component
public class DataSeeder implements CommandLineRunner {
    private BookRepository bor;
    private BookInventoryRepository bir;
    private MemberRepository mbr;
    private MemberAccountRepository mar;
    private LoanRepository lor;
    private PasswordEncoder pe;

    public DataSeeder(BookRepository bor, BookInventoryRepository bir, MemberRepository mbr,
            MemberAccountRepository mar, LoanRepository lor, PasswordEncoder pe) {
        this.bor = bor;
        this.bir = bir;
        this.mbr = mbr;
        this.mar = mar;
        this.lor = lor;
        this.pe = pe;
    }

    @Override
    public void run(String... args) {
        if (bor.count() == 0) {
            seedBook("클린 코드", "로버트 마틴", "김영한", "기술서", null, 2008, 3, 3);
            seedBook("달러구트 꿈 백화점", "이미예", null, "소설", "판타지", 2020, 5, 2);
            seedBook("코스모스", "칼 세이건", "홍승수", "과학", null, 1980, 2, 0);
            seedBook("아몬드", "손원평", null, "소설", "성장", 2017, 4, 4);
            seedBook("사피엔스", "유발 하라리", "조현욱", "인문", null, 2011, 3, 1);

            for (int i = 0 ; i < 51 ; i ++) {
                seedBook("임의책" + i, "임의 저자" + i, "임의 번역가" + i , "인문", null, 2011+i, i+1, i);
            }
        }

        if (mbr.count() == 0) {
            // member1: 정상 대출 1건(안 늦음) 보유, 그대로 갖고 있음
            Member m1 = seedMember("김민준", "1995-03-12");
            seedMemberAccount("member1", "pass123", m1);
            seedLoan(m1, 1, LocalDate.now().minusDays(2), LocalDate.now().plusDays(5));

            // member2: 연체된 대출 1건 보유 (스케줄러가 집계하기 전 상태로 테스트 가능)
            Member m2 = seedMember("이서연", "1998-07-20");
            seedMemberAccount("member2", "pass123", m2);
            seedLoan(m2, 2, LocalDate.now().minusDays(20), LocalDate.now().minusDays(10));

            // member3: 대출 없음, 새로 빌리기/계정흐름 테스트용
            Member m3 = seedMember("박지호", "2001-11-02");
            seedMemberAccount("member3", "pass123", m3);
        }
    }

    private void seedBook(String title, String author, String translator, String category, String genre,
            int publishedYear, int totalCopies, int availableCopies) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setTranslator(translator);
        book.setCategory(category);
        book.setGenre(genre);
        book.setPublishedYear(publishedYear);
        bor.save(book);

        BookInventory inventory = new BookInventory();
        inventory.setBook(book);
        inventory.setTotalCopies(totalCopies);
        inventory.setAvailableCopies(availableCopies);
        bir.save(inventory);
    }

    private Member seedMember(String name, String birthDate) {
        Member member = new Member();
        member.setName(name);
        member.setBirthDate(LocalDate.parse(birthDate));
        member.setCreateDate(LocalDate.now());
        member.setLoanCount(0);
        member.setRenewalCount(0);
        member.setOverdueCount(0);
        mbr.save(member);
        return member;
    }

    private void seedMemberAccount(String accountName, String rawPassword, Member member) {
        MemberAccount account = new MemberAccount();
        account.setAccountName(accountName);
        account.setPassword(pe.encode(rawPassword));
        account.setMember(member);
        mar.save(account);
    }

    private void seedLoan(Member member, int bookInventoryId, LocalDate startDate, LocalDate expireDate) {
        BookInventory inventory = bir.findById(bookInventoryId).orElseThrow();
        inventory.setAvailableCopies(inventory.getAvailableCopies() - 1);
        bir.save(inventory);

        Loan loan = new Loan();
        loan.setMember(member);
        loan.setBookInventory(inventory);
        loan.setStartDate(startDate);
        loan.setExpireDate(expireDate);
        loan.setReturned(false);
        loan.setOverdueCounted(false);
        loan.setRenewalDuration(0);
        lor.save(loan);

        member.setLoanCount(member.getLoanCount() + 1);
        mbr.save(member);
    }
}
