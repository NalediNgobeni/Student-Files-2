package za.ac.cput.vehiclesystem.factory;

import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.domain.Name;

public class AgentFactory {

    public static Agent buildAgent(String agentId, String firstName, String middleName,
                                   String lastName, String email, String mobile) {
        Name name = new Name.Builder()
                .firstName(firstName)
                .middleName(middleName)
                .lastName(lastName)
                .build();

        return buildAgent(agentId, name, email, mobile);
    }


    public static Agent buildAgent(String agentId, Name name, String email, String mobile) {
        if (name == null) return null;

        return new Agent.Builder()
                .agentId(agentId)
                .name(name)
                .email(email)
                .mobile(mobile)
                .build();
    }
}