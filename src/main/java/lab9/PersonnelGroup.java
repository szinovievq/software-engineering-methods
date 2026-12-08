package lab9;

import lab7.Employee;

import java.util.ArrayList;
import java.util.List;

final class PersonnelGroup implements PersonnelNode {
    private final String name;
    private final List<PersonnelNode> children = new ArrayList<>();

    PersonnelGroup(String name) {
        this.name = name;
    }

    PersonnelGroup addGroup(String name) {
        PersonnelGroup group = new PersonnelGroup(name);
        children.add(group);
        return group;
    }

    void addEmployee(Employee employee) {
        children.add(new EmployeeEntry(employee));
    }

    PersonnelGroup findGroup(String name) {
        if (this.name.equals(name)) {
            return this;
        }
        for (PersonnelNode child : children) {
            if (child instanceof PersonnelGroup group) {
                PersonnelGroup found = group.findGroup(name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    @Override
    public PersonnelGroup copy() {
        PersonnelGroup copy = new PersonnelGroup(name);
        for (PersonnelNode child : children) {
            copy.children.add(child.copy());
        }
        return copy;
    }

    @Override
    public void appendTree(StringBuilder tree, int depth) {
        tree.append("  ".repeat(depth)).append(name).append(System.lineSeparator());
        for (PersonnelNode child : children) {
            child.appendTree(tree, depth + 1);
        }
    }

    @Override
    public void collectEmployees(List<Employee> employees) {
        for (PersonnelNode child : children) {
            child.collectEmployees(employees);
        }
    }
}
