import java.util.*;

// A club of a school. The members are kept in ONE Set of type String: TreeSet keeps the names in alphabetical order.
public class Club {
    private String name;             // the name of the club, such as "Chess Club"
    private Set<String> members;     // the names of the members, without duplicates

    // Constructs a club with the given name and no members.
    public Club(String name) {
        this.name = name;
        members = new TreeSet<String>();
    }

    // Returns the name of the club.
    public String getName() {
        return name;
    }

    // Adds the student to the club. Returns true for a new member and false if not.
    public boolean join(String student) {
        return members.add(student);
    }

    // Returns true if the student is a member of the club.
    public boolean isMember(String student) {
        return members.contains(student);
    }

    // Returns the number of members.
    public int size() {
        return members.size();
    }

    // Returns a NEW set of the students who are members of both clubs. Keep the original clubs.
    public Set<String> commonWith(Club other) {
        Set<String> common = new TreeSet<String>(members);
        common.retainAll(other.members);
        return common;
    }

    // Returns a NEW set of the students who are members of at least one of the two clubs.
    public Set<String> allWith(Club other) {
        Set<String> all = new TreeSet<String>(members);
        all.addAll(other.members);
        return all;
    }

    // Returns a NEW set of the members of this club who are not members of the other club.
    public Set<String> onlyHere(Club other) {
        Set<String> onlyHere = new TreeSet<String>(members);
        onlyHere.removeAll(other.members);
        return onlyHere;
    }

    // Removes every member whose name is not in the set of students who paid the dues.
    // Returns how many members were removed. Using Iterator for walking and removing.
    public int removeUnpaid(Set<String> paid) {
        int count = 0;
        Iterator<String> it = members.iterator();
        while (it.hasNext()) {
            String student = it.next();
            if (!paid.contains(student)) {
                it.remove();
                count++;
            }
        }
        return count;
    }

    // Returns the name, the number of members and the members, such as: Chess Club (5 members): [Ana, Ben, Cy, Dee, Eli]
    public String toString() {
        return name + " (" + size() + " members): " + members.toString();
    }
}
