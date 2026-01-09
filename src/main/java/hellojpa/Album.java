package hellojpa;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * @author jiyoon
 */

@Entity
@DiscriminatorValue("A")
public class Album extends Item{

    private String artist;
}
