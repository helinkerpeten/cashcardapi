package example.cashcard;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("CASH_CARD")
record CashCard(@Id @Column("ID") Long id, @Column("AMOUNT") Double amount) {
}
