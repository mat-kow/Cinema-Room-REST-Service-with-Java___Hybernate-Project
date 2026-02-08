package cinema.model;

import java.util.Objects;

//@Getter @Setter
public final class Seat {
    private int row;
    private int column;
    private final int price;

    public Seat(int row, int col) {
        this.row = row;
        this.column = col;
        if (row <= 4) price = 10;
        else price = 8;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return row == seat.row && column == seat.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
}
