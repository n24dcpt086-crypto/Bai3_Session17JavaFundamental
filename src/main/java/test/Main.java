package test;

import dao.BookDAO;
import entity.Book;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection con = null;
        BookDAO bookDAO = new BookDAO();
        while(true) {
            System.out.println("----------QUẢN LÝ THƯ VIỆN------------");
            System.out.println("1. Thêm sách");
            System.out.println("2. Cập nhật sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Tìm sách theo tác giả");
            System.out.println("5. Hiển thị tất cả sách");
            System.out.println("0. Thoát");
            System.out.println("Nhập lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch(choice) {
                case 1:
                    System.out.println("Nhập tên sách: ");
                    String title = sc.nextLine();
                    System.out.println("Nhập tác giả: ");
                    String author = sc.nextLine();
                    System.out.println("Nhập năm xuất bản: ");
                    int published_year = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    Book book = new Book(0, title, author, published_year, price);
                    bookDAO.addBook(book);
                    break;
                case 2:
                    System.out.println("Nhập id cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập tên sách mới: ");
                    String newtitle = sc.nextLine();
                    System.out.println("Nhập tác giả mới: ");
                    String newauthor = sc.nextLine();
                    System.out.println("Nhập năm xuất bản mới: ");
                    int newpublished_year = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhấp giá mới: ");
                    Double newprice = Double.parseDouble(sc.nextLine());
                    Book updateBook = new Book(updateId,newtitle,newauthor,newpublished_year,newprice);
                    bookDAO.updateBook(updateId, updateBook);
                    break;
                case 3:
                    System.out.println("Nhập Id cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    bookDAO.deleteBook(deleteId);
                    break;
                case 4:
                    System.out.println("Nhập tên tác giả: ");
                    String searchAuthor = sc.nextLine();
                    List<Book> books = bookDAO.findBooksByAuthor(searchAuthor);
                    if(books.isEmpty()) {
                        System.out.println("Không tìm thấy sách!");
                    } else {
                        books.forEach(System.out::println);
                    }
                    break;
                case 5:
                    List<Book> allBooks = bookDAO.listAllBooks();
                    if(allBooks.isEmpty()) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        allBooks.forEach(System.out::println);
                    }
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
