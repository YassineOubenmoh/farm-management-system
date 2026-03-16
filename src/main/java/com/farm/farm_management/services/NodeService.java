package com.farm.farm_management.services;

import com.farm.farm_management.dtos.FarmRequest;
import com.farm.farm_management.dtos.FarmResponse;
import com.farm.farm_management.dtos.NodeRequest;
import com.farm.farm_management.dtos.NodeResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Node;
import com.farm.farm_management.repositories.FarmRepository;
import com.farm.farm_management.repositories.NodeRepository;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Builder
public class NodeService {

    private final NodeRepository nodeRepository;

    @Autowired
    public NodeService(NodeRepository nodeRepository) {
        this.nodeRepository = nodeRepository;
    }

    public Node addNode(NodeRequest nodeRequest) {
        Node node = mapToNode(nodeRequest);
        return nodeRepository.save(node);
    }

    public Node mapToNode(NodeRequest nodeRequest) {
        return Node.builder()
                .id(nodeRequest.getId())
                .nodeName(nodeRequest.getNodeName())
                .build();
    }

    public List<NodeResponse> getAllNodes() {
        List<Node> nodes = nodeRepository.findAll();
        return nodes.stream().map(this::mapToNodeResponse).toList();
    }

    public NodeResponse mapToNodeResponse(Node node) {
        return NodeResponse.builder()
                .id(node.getId())
                .nodeName(node.getNodeName())
                .build();
    }

    @Transactional
    public Node updateNode(UUID id, Node updatedNode) {
        Node existingNode = nodeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Node with ID " + id + " not found"));

        existingNode.setNodeName(updatedNode.getNodeName());

        return nodeRepository.save(existingNode);
    }

    public NodeResponse getNodeById(UUID id) {
        Node node = nodeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Node with ID " + id + " not found"));
        return mapToNodeResponse(node);
    }

    @Transactional
    public void deleteNode(UUID id) {
        if (!nodeRepository.existsById(id)) {
            throw new UserNotFoundException("Node with ID " + id + " not found");
        }
        nodeRepository.deleteById(id);
    }



    //Get Nodes By Farm Id
    public List<NodeResponse> getNodesByFarmId(UUID adminId) {
        List<Node> nodes = nodeRepository.findByFarmId(adminId);
        return nodes.stream().map(this::mapToNodeResponse).toList();
    }
}
