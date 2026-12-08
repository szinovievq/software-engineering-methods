package lab9;

final class DepartmentHistory {
    private Department.Memento snapshot;

    void save(Department department) {
        snapshot = department.save();
    }

    boolean restore(Department department) {
        if (snapshot == null) {
            return false;
        }
        department.restore(snapshot);
        return true;
    }
}
