package com.example.crudh2.entiry;

import jakarta.persistence.*;


import java.util.List;

@Entity
@Table(name = "dept")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Matches AUTO_INCREMENT
    private Long id;

    @Column(name = "dept_name", nullable = false, length = 100)
    private String deptName;

    @Column(name = "location", length = 100)
    private String location;

    // Bi-directional relationship (Optional)
    // 'mappedBy' points to the field name in the Employee class
    @OneToMany(mappedBy = "dept", cascade = CascadeType.ALL)
    private List<Employee> employees;

}
