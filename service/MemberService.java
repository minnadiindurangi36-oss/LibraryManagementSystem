package service;

import dao.MemberDAO;
import model.Member;

import java.util.List;

public class MemberService {

    private MemberDAO memberDAO = new MemberDAO();

    public boolean addMember(Member member) {

        if (member.getMemberId() == null || member.getMemberId().trim().isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return false;
        }

        if (member.getFullName() == null || member.getFullName().trim().isEmpty()) {
            System.out.println("Full name cannot be empty!");
            return false;
        }

        if (member.getEmail() == null || member.getEmail().trim().isEmpty()) {
            System.out.println("Email cannot be empty!");
            return false;
        }

        if (member.getPhoneNumber() == null || member.getPhoneNumber().trim().isEmpty()) {
            System.out.println("Phone number cannot be empty!");
            return false;
        }

        if (member.getRegistrationDate() == null) {
            System.out.println("Registration date cannot be empty!");
            return false;
        }

        if (memberDAO.getMemberById(member.getMemberId()) != null) {
            System.out.println("Member ID already exists!");
            return false;
        }

        return memberDAO.addMember(member);
    }

    public List<Member> getAllMembers() {
        return memberDAO.getAllMembers();
    }

    public boolean updateMember(Member member) {

        if (member.getMemberId() == null || member.getMemberId().trim().isEmpty()) {
            return false;
        }

        if (member.getFullName() == null || member.getFullName().trim().isEmpty()) {
            return false;
        }

        return memberDAO.updateMember(member);
    }

    public boolean deleteMember(String memberId) {

        if (memberId == null || memberId.trim().isEmpty()) {
            return false;
        }

        return memberDAO.deleteMember(memberId);
    }

    public Member getMemberById(String memberId) {

        if (memberId == null || memberId.trim().isEmpty()) {
            return null;
        }

        return memberDAO.getMemberById(memberId);
    }
}