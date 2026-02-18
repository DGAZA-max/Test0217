package com.sparta.test0217.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.Length;

@Getter // 데이터를 외부로 전달하기 위한 롬복 어노테이션
@Entity // 엔티티 클래스임을 알림
@Table(name = "name") // 테이블 이름을 지정해줌
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자로 만들어주고 수정 못하게 막음

public class User {

    @Id  // = PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 자동 번호 생성
    private Long id;
    @Column(length = 50, nullable = false) // 열의 속성을 지정해줌. 문자 길이는 50
    private String name;
    @Column(unique = true, nullable = false) // 열의 속성을 지정, 유일하게 만듦
    private String email;
    private String address; // 어노테이션이 없어도 모든 필드를 DB 컬럼으로 인식

    public User(String name, String email, String address){
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public void update(String name, String email, String address){
        this.name = name;
        this.email = email;
        this.address = address;
    }
}
