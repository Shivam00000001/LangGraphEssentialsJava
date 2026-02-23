package com.learning.langgraph.application.graph;

import com.learning.langgraph.domain.state.ChatAgentState;
import org.bsc.langgraph4j.CompiledGraph;
import com.learning.langgraph.domain.node.EchoNode;
import static org.bsc.langgraph4j.action.AsyncNodeAction.node_async;
import org.bsc.langgraph4j.GraphStateException;
import org.bsc.langgraph4j.StateGraph;

public class EchoGraphFactory {


    EchoNode echoNode = new EchoNode();

    public CompiledGraph<ChatAgentState> build() throws GraphStateException {

        StateGraph<ChatAgentState> graph =
                new StateGraph<>(
                        ChatAgentState.SCHEMA,
                        ChatAgentState::new)
                        .addNode("echo", node_async(echoNode))
                        .addEdge(StateGraph.START, "echo")
                        .addEdge("echo", StateGraph.END);

        return graph.compile();
    }

}
