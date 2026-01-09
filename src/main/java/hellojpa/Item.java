package hellojpa;

import jakarta.persistence.*;

/**
 * @author jiyoon
 */

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//@DiscriminatorColumn //InheritanceType.SINGLE_TABLE이면 없어도 자동으로 DTYPE 컬럼이 생성됨
public abstract class Item { //추상 클래스로

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private int price;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
