class College {
    private String collegeName;
    private int totalStudents;

    College(String collegeName, int totalStudents) {
        this.collegeName = collegeName;
        this.totalStudents = totalStudents;
    }

    String getCollegeName() {
        return collegeName;
    }

    int getTotalStudents() {
        return totalStudents;
    }
}
