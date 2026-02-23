package com.learning.langgraph.domain.node;

import com.learning.langgraph.domain.state.ChatAgentState;
import org.bsc.langgraph4j.action.NodeAction;

import java.util.List;
import java.util.Map;

public class EchoNode implements NodeAction<ChatAgentState> {

    @Override
    public Map<String, Object> apply(ChatAgentState chatAgentState) {
        return Map.of(
                ChatAgentState.MESSAGES,
                List.of("Hello from EchoNode")
        );
    }
}
