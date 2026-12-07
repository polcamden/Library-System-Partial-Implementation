import java.util.ArrayList;

public class MemberManager {
    private static MemberManager instance;
    ArrayList<Member> members = new ArrayList<>();

    public static MemberManager getInstance(){
        if(instance == null){
            instance = new MemberManager();
        }

        return instance;
    }

    public Member getMemberByID(String memberID){
        for (int i = 0; i < members.size(); i++) {
            Member mem = members.get(i);

            if(mem.getMemberId().equals(memberID)){
                return mem;
            }
        }

        return null;
    }

    public void addMember(Member member){
        members.add(member);
    }

    public static void resetInstance() {
        instance = null;
    }
}
