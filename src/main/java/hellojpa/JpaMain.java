package hellojpa;

import jakarta.persistence.*;
import org.hibernate.Hibernate;
import org.hibernate.jpa.internal.PersistenceUnitUtilImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * @author jiyoon
 */
public class JpaMain {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

            Member member = new Member();
            member.setUsername("member1");
            member.setHomeAddress(new Address("homeCity", "street", "10000"));

            member.getFavoriteFoods().add("치킨");
            member.getFavoriteFoods().add("피자");

            member.getAddressHistory().add(new AddressEntity("old1", "street", "10000"));
            member.getAddressHistory().add(new AddressEntity("old2", "street", "10000"));

            em.persist(member);

            em.flush();
            em.clear();

            System.out.println("============START===========");
            Member findMember = em.find(Member.class, member.getId());

//            //homeCity -> newCity
//            Address a = findMember.getHomeAddress();
//            findMember.setHomeAddress(new Address("newCity", a.getStreet(), a.getZipcode()));
//
//            //치킨 -> 한식
//            findMember.getFavoriteFoods().remove("치킨");
//            findMember.getFavoriteFoods().add("한식");

            findMember.getAddressHistory().add(new AddressEntity("old1", "street", "10000"));
            findMember.getAddressHistory().add(new AddressEntity("old2", "street", "10000"));


//            List<Address> addressHistory = findMember.getAddressHistory();
//            for (Address address : addressHistory) {
//                System.out.println("address = " + address.getCity());
//            }
//
//            Set<String> favoriteFoods = findMember.getFavoriteFoods();
//            for (String favoriteFood : favoriteFoods) {
//                System.out.println("favoriteFood = " + favoriteFood);
//            }

//            Address address = new Address("city", "street", "10000");
//
//            Member member = new Member();
//            member.setUsername("member1");
//            member.setHomeAddress(address);
//            em.persist(member);
//
//            Address newAddress = new Address("NewCity", address.getStreet(), address.getZipcode());
//            member.setHomeAddress(newAddress);

//            Address copyAddress = new Address(address.getCity(), address.getStreet(), address.getZipcode());
//
//            Member member2 = new Member();
//            member2.setUsername("member2");
//            member2.setHomeAddress(copyAddress);
//            em.persist(member2);
//
//            //
//            member.getHomeAddress().setCity("newCity");

//            member.setUsername("hello");
//            member.setHomeAddress(new Address("city", "street", "10000"));
//            member.setWorkPeriod(new Period());
//            em.persist(member);

//            Child child1 = new Child();
//            Child child2 = new Child();
//
//            Parent parent = new Parent();
//            parent.addChild(child1);
//            parent.addChild(child2);
//
//            em.persist(parent);
////            em.persist(child1);
////            em.persist(child2);
//
//            em.flush();
//            em.clear();
//
//            Parent findParent = em.find(Parent.class, parent.getId());
//            findParent.getChildList().remove(0);
//            em.remove(findParent);

//            em.persist(child1);
//            em.persist(child2);

//            Team team = new Team();
//            team.setName("teamA");
//            em.persist(team);
//
//            Team teamB = new Team();
//            teamB.setName("teamB");
//            em.persist(teamB);
//
//            Member member1 = new Member();
//            member1.setUsername("member1");
//            member1.setTeam(team);
//            em.persist(member1);
//
//            Member member2= new Member();
//            member2.setUsername("member2");
//            member2.setTeam(teamB);
//            em.persist(member2);
//
////            Member member2 = new Member();
////            member2.setUsername("member2");
////            em.persist(member2);
//
//            em.flush();
//            em.clear();
//
//            List<Member> members = em.createQuery("select m from Member m join fetch m.team", Member.class)
//                    .getResultList();

//            Member m = em.find(Member.class, member1.getId());
//
//            System.out.println("m = " + m.getTeam().getClass());
//
//            System.out.println("==============");
//            System.out.println(m.getTeam().getName());
//            System.out.println("==============");

////            Member m1 = em.find(Member.class,member1.getId());
//            Member refMember = em.getReference(Member.class, member1.getId());
//            System.out.println("refMember = " + refMember.getClass()); //Proxy
////            refMember.getUsername(); //강제호출
//
//            Hibernate.initialize(refMember); //강제초기화
////            System.out.println("isLoaded = " + emf.getPersistenceUnitUtil().isLoaded(refMember));


////            em.detach(refMember);
////            em.close();
//            em.clear();
//
//            refMember.getUsername();

//            Member findMember = em.find(Member.class, member1.getId());
//            System.out.println("findMember = " + findMember.getClass()); //Member
//
//            System.out.println("a == a : " + (refMember == findMember));



//            Member m2 = em.find(Member.class,member2.getId());
//
////            System.out.println("m1 == m2: " + (m1.getClass() == m2.getClass()));
//            System.out.println("m1 == m2: " + (m1 instanceof Member));
//            System.out.println("m1 == m2: " + (m2 instanceof Member));

//            Member findMember = em.getReference(Member.class, member.getId());
//            System.out.println("findMember = " + findMember.getClass());

//            Member findMember = em.find(Member.class, member.getId());
//            System.out.println("findMemberId" + findMember.getId());

//            Member member = new Member();
//            member.setCreatedBy("Kim");
//            member.setCreatedDate(LocalDateTime.now());
//            em.persist(member);
//
//            em.flush();
//            em.clear();


//            Movie movie = new Movie();
//            movie.setDirector("aaaa");
//            movie.setActor("bbbb");
//            movie.setName("바람과함께사라지다");
//            movie.setPrice(10000);
//            em.persist(movie);
//
//            em.flush();
//            em.clear();
//
//            Movie findMovie = em.find(Movie.class, movie.getId());
//            System.out.println("findMovie = " + findMovie);



//            Member member = new Member();
//            member.setUsername("member1");
//
//            em.persist(member);
//
//            Team team = new Team();
//            team.setName("teamA");
//            team.getMembers().add(member);
//            em.persist(team);
//
//
//            Member member = new Member();
//            member.setUsername("member1");
//            member.changeTeam(team); //** 같이 넣어야 함
//            em.persist(member);
//
////            team.addMember() //member를 update 하거나 team에 add를 하거나
//
////            team.getMembers().add(member);  //** 같이 넣어야 함 // member에서 this 로 넣어주는 걸로 대체
//
//            //캐시 지우기
//            em.flush();
//            em.clear();
//
//            Team findTeam = em.find(Team.class, team.getId());
//            List<Member> members = findTeam.getMembers();
//
//            System.out.println("================");
//            System.out.println("members = " + findTeam);
//            System.out.println("================");



//            Member findMember = em.find(Member.class, member.getId());
//            List<Member> members = findMember.getTeam().getMembers();
//
//            for (Member m : members) {
//                System.out.println("m = " + m.getUsername());
//            }
//
//
//            Team findTeam = findMember.getTeam();
//            System.out.println("findTeam = " + findTeam.getName());
//
//            //
//            Team newTeam = em.find(Team.class, 100L);
//            findMember.setTeam(newTeam);


//            Member member = new Member();
////            member.setId("ID_b");
//            member.setUsername("A");
//
//            Member member2 = new Member();
//            member2.setUsername("B");
//
//            Member member3 = new Member();
//            member3.setUsername("C");
//
//            em.persist(member);
//            em.persist(member2);
//            em.persist(member3);
//
//            //영속
////            Member member1 = new Member(150L, "A");
////            Member member2 = new Member(160L, "A");
////            em.persist(member1);
////            em.persist(member2);
//
////            Member member = new Member(200L, "member200");
////            em.persist(member);
////
////            em.flush();
//
//
////            Member member = em.find(Member.class, 150L);
////            member.setName("AAAAA");
////
////            em.clear();
////
////            Member member2 = em.find(Member.class, 150L);
////
//////            em.detach(member);
////
////            System.out.println("================");
//
////            //비영속
////            Member member = new Member();
////            member.setId(102L);
////            member.setName("HelloJPA");
////
////            //영속
////            System.out.println("=== BEFORE ===");
////            em.persist(member);
////            System.out.println("=== AFTER ===");
//
////            Member findMember1 = em.find(Member.class, 101L);
////            Member findMember2 = em.find(Member.class, 101L);
//
////            System.out.println(findMember1 == findMember2);
////
////            Member findMember = em.find(Member.class, 102L);
////
////            System.out.println("findMember.id = " + findMember.getId());
////            System.out.println("findMember.name = " + findMember.getName());
//
//            //CREATE
////            Member member = new Member();
////            member.setId(2L);
////            member.setUsername("HelloB");
////            em.persist(member);
//
////            Member findMember = em.find(Member.class, 1L);
//            //SELECT
////            System.out.println("findMember.id = " + findMember.getId());
////            System.out.println("findMember.name = " + findMember.getName());
//
//            //UPDATE
////            findMember.setName("HelloJPA");
//
////            List<Member> result = em.createQuery("select m from Member as m", Member.class)
////                    .setFirstResult(5)
////                    .setMaxResults(8)
////                    .getResultList();
////            for (Member member : result) {
////                System.out.println("member.name = " + member.getName());
////            }
////

            tx.commit();


        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }

        emf.close();

    }


}
