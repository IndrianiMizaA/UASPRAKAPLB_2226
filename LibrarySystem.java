import java.util.*;

public class LibrarySystem {

    private Library library;
    private Notifier notifier;
    private List<BorrowTransaction> transactions;

    public LibrarySystem() {
        library = Library.getInstance();      // Singleton
        notifier = Notifier.getInstance();    // Singleton
        transactions = new ArrayList<>();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Masukkan role Anda (admin/anggota/keluar):");
            String role = scanner.nextLine();
            switch (role.toLowerCase()) {
                case "admin":
                    adminMenu(scanner);
                    break;
                case "anggota":
                    memberMenu(scanner);
                    break;
                case "keluar":
                    System.out.println("Keluar dari sistem. Terima kasih!");
                    return;
                default:
                    System.out.println("Role tidak dikenali. Coba lagi.");
            }
        }
    }

    private void adminMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n=== Menu Admin ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Lihat Koleksi Buku");
            System.out.println("3. Keluar");
            System.out.print("Pilihan Anda: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Masukkan judul buku: ");
                    String title = scanner.nextLine();
                    library.addBook(title);
                    System.out.println("Buku berhasil ditambahkan: " + title);
                    break;
                case "2":
                    library.viewBooks();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }
        }
    }

    private void memberMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n=== Menu Anggota ===");
            System.out.println("1. Lihat Koleksi Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilihan Anda: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    library.viewBooks();
                    break;

                case "2":
                    System.out.print("Masukkan nama Anda: ");
                    String name = scanner.nextLine();
                    System.out.print("Masukkan judul buku yang ingin dipinjam: ");
                    String bookTitle = scanner.nextLine();

                    if (library.borrowBook(bookTitle)) {
                        BorrowTransaction transaction = new BorrowTransaction.Builder()
                                .setBookTitle(bookTitle)
                                .setMemberName(name)
                                .setBorrowDate(new Date())
                                .build();

                        transactions.add(transaction);
                        notifier.notifyAllObservers("Buku '" + bookTitle + "' telah dipinjam oleh " + name + ".");
                        System.out.println("Buku berhasil dipinjam: " + transaction);
                    } else {
                        System.out.println("Buku tidak tersedia.");
                    }
                    break;

                case "3":
                    System.out.print("Masukkan nama Anda: ");
                    String memberName = scanner.nextLine();
                    System.out.print("Masukkan judul buku yang ingin dikembalikan: ");
                    String returnBookTitle = scanner.nextLine();

                    Optional<BorrowTransaction> transaction = transactions.stream()
                            .filter(t -> t.getBookTitle().equalsIgnoreCase(returnBookTitle) &&
                                    t.getMemberName().equalsIgnoreCase(memberName) &&
                                    t.getStatus().equals("Dipinjam"))
                            .findFirst();

                    if (transaction.isPresent()) {
                        BorrowTransaction returnedTransaction = transaction.get();
                        returnedTransaction.markAsReturned();
                        library.returnBook(returnBookTitle);

                        notifier.notifyAllObservers(
                                "Buku '" + returnBookTitle + "' telah dikembalikan oleh " + memberName + ".");

                        System.out.println("Buku berhasil dikembalikan: " + returnedTransaction);
                    } else {
                        System.out.println("Transaksi peminjaman tidak ditemukan atau buku sudah dikembalikan.");
                    }
                    break;

                case "4":
                    return;

                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }
        }
    }

    public static void main(String[] args) {
        new LibrarySystem().run();
    }
}