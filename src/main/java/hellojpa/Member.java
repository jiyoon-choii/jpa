package hellojpa;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.locks.Lock;

/**
 * @author jiyoon
 */

@Entity
public class Member /*extends BaseEntity*/ {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "USERNAME")
    private String username;

    //기간 Period
    @Embedded
    private Period workPeriod;

    //주소
    @Embedded
    private Address homeAddress;

    @ElementCollection
    @CollectionTable(name = "FAVORITE_FOOD", joinColumns =
                        @JoinColumn(name="MEMBER_ID"))
    @Column(name="FOOD_NAME")
    private Set<String> favoriteFoods = new HashSet<>();

//    @ElementCollection
//    @CollectionTable(name = "ADDRESS", joinColumns =
//                        @JoinColumn(name="MEMBER_ID"))
//    private List<Address> addressHistory = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "MEMBER_ID")
    private List<AddressEntity> addressHistory = new ArrayList<>();

//    //주소
//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(name="city",
//                    column = @Column(name="WORK_CITY")),
//            @AttributeOverride(name="street",
//                    column = @Column(name="WORK_STREET")),
//            @AttributeOverride(name="zipcode",
//                    column = @Column(name="WORK_ZIPCODE"))
//    })
//    private Address workAddress;


////    @Column(name = "TEAM_ID")
////    private Long teamId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn//(name = "TEAM_ID", insertable = false, updatable = false)
//    private Team team;
//
////    @OneToOne
////    @JoinColumn(name = "LOCKER_ID")
////    private Locker locker;
////
////    @OneToMany(mappedBy = "member")
//////    @JoinTable(name = "MEMBER_PRODUCT")
////    private List<MemberProduct> memberProducts = new ArrayList<>();
//
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

////    public Long getTeamId() {
////        return teamId;
////    }
////
////    public void setTeamId(Long teamId) {
////        this.teamId = teamId;
////    }
//
//
////    public Team getTeam() {
////        return team;
////    }
////
////    public void changeTeam(Team team) {
////        this.team = team;
////        team.getMembers().add(this);
////    }
////
////    public void setTeam(Team team) {
////        this.team = team;
////        team.getMembers().add(this);
////    }
////
////    @Override
////    public String toString() {
////        return "Member{" +
////                "id=" + id +
////                ", username='" + username + '\'' +
////                ", team=" + team +
////                '}';
////    }
//
//
//    public Team getTeam() {
//        return team;
//    }
//
//    public void setTeam(Team team) {
//        this.team = team;
//    }
//
////    public Locker getLocker() {
////        return locker;
////    }
////
////    public void setLocker(Locker locker) {
////        this.locker = locker;
////    }
////
////    public List<MemberProduct> getMemberProducts() {
////        return memberProducts;
////    }
////
////    public void setMemberProducts(List<MemberProduct> memberProducts) {
////        this.memberProducts = memberProducts;
////    }


    public Period getWorkPeriod() {
        return workPeriod;
    }

    public void setWorkPeriod(Period workPeriod) {
        this.workPeriod = workPeriod;
    }

    public Address getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(Address homeAddress) {
        this.homeAddress = homeAddress;
    }

    public Set<String> getFavoriteFoods() {
        return favoriteFoods;
    }

    public void setFavoriteFoods(Set<String> favoriteFoods) {
        this.favoriteFoods = favoriteFoods;
    }

    public List<AddressEntity> getAddressHistory() {
        return addressHistory;
    }

    public void setAddressHistory(List<AddressEntity> addressHistory) {
        this.addressHistory = addressHistory;
    }
}
