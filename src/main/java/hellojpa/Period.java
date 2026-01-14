package hellojpa;

import jakarta.persistence.Embeddable;
import org.hibernate.query.NativeQuery;

import java.time.LocalDateTime;

/**
 * @author jiyoon
 */
@Embeddable
public class Period {
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
}
