package com.learning.langgraph.sanity;

import com.learning.langgraph.application.graph.EchoGraphFactory;
import com.learning.langgraph.application.runner.GraphRunner;
import com.learning.langgraph.domain.state.ChatAgentState;
import org.bsc.langgraph4j.CompiledGraph;

import java.util.Map;

public class Sanity {
    public static void main(String[] args) throws Exception {

        EchoGraphFactory factory = new EchoGraphFactory();
        GraphRunner runner = new GraphRunner();

        CompiledGraph<ChatAgentState> graph = factory.build();
        ChatAgentState finalState =
                runner.run(graph, new ChatAgentState(Map.of()));

        System.out.println(finalState.messages());
    }
}
