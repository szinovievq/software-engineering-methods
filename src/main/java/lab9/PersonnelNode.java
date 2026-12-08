package lab9;

import lab7.Employee;

import java.util.List;

interface PersonnelNode {
    PersonnelNode copy();

    void appendTree(StringBuilder tree, int depth);

    void collectEmployees(List<Employee> employees);
}
