/**
 * menggunakan Design Pattern Builder
 */

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

public class BorrowTransaction {
    private String bookTitle;
    private String memberName;
    private String borrowDate;
    private String dueDate;
    private String status;

    private BorrowTransaction(Builder builder) {
        this.bookTitle = builder.bookTitle;
        this.memberName = builder.memberName;
        this.borrowDate = builder.borrowDate;
        this.dueDate = builder.dueDate;
        this.status = "Dipinjam";
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getStatus() {
        return status;
    }

    public void markAsReturned() {
        this.status = "Dikembalikan";
    }

    @Override
    public String toString() {
        return "Transaksi Peminjaman [Judul Buku=" + bookTitle +
                ", Nama Anggota=" + memberName +
                ", Tanggal Peminjaman=" + borrowDate +
                ", Tanggal Jatuh Tempo=" + dueDate +
                ", Status=" + status + "]";
    }

    public static class Builder {
        private String bookTitle;
        private String memberName;
        private String borrowDate;
        private String dueDate;

        public Builder setBookTitle(String bookTitle) {
            this.bookTitle = bookTitle;
            return this;
        }

        public Builder setMemberName(String memberName) {
            this.memberName = memberName;
            return this;
        }

        public Builder setBorrowDate(Date date) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            this.borrowDate = sdf.format(date);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            this.dueDate = sdf.format(calendar.getTime());
            return this;
        }

        public BorrowTransaction build() {
            return new BorrowTransaction(this);
        }
    }
}