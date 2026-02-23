package com.learning.langgraph.application.runner;

import com.learning.langgraph.domain.state.ChatAgentState;
import org.bsc.langgraph4j.CompiledGraph;

public class GraphRunner {

    public ChatAgentState run(
            CompiledGraph<ChatAgentState> graph,
            ChatAgentState initialState
    ) {

        return graph
                .invoke(initialState.data())
                .orElseThrow(() ->
                        new IllegalStateException("Graph returned empty result"));
    }

}
