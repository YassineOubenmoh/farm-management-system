package com.farm.farm_management.controllers;

import com.farm.farm_management.dtos.FarmRequest;
import com.farm.farm_management.dtos.FarmResponse;
import com.farm.farm_management.dtos.NodeRequest;
import com.farm.farm_management.dtos.NodeResponse;
import com.farm.farm_management.exceptions.UserNotFoundException;
import com.farm.farm_management.models.Farm;
import com.farm.farm_management.models.Node;
import com.farm.farm_management.services.FarmService;
import com.farm.farm_management.services.NodeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/node")
public class NodeController {

    private static final Logger logger = LoggerFactory.getLogger(NodeController.class);

    private final NodeService nodeService;
    public NodeController(NodeService nodeService) {
        this.nodeService = nodeService;
    }


    @GetMapping("/find/{id}")
    public ResponseEntity<NodeResponse> getNodeById(@PathVariable UUID id) {
        try {
            NodeResponse nodeResponse = nodeService.getNodeById(id);
            return new ResponseEntity<>(nodeResponse, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error fetching node by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error fetching node by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<NodeResponse>> getAllNodes() {
        List<NodeResponse> nodeResponses = nodeService.getAllNodes();
        return new ResponseEntity<>(nodeResponses, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Node> addNode(@RequestBody NodeRequest nodeRequest) {
        Node newNode = nodeService.addNode(nodeRequest);
        return new ResponseEntity<>(newNode, HttpStatus.CREATED);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<Node> updateNode(@PathVariable UUID id, @RequestBody Node node) {
        Node nodeUpdated = nodeService.updateNode(id, node);
        return new ResponseEntity<>(nodeUpdated, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNode(@PathVariable UUID id) {
        try {
            nodeService.deleteNode(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (UserNotFoundException e) {
            logger.error("Error deleting node by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Unexpected error deleting node by ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }




    // Get Nodes By Farm ID
    @GetMapping("/farm/{farmId}")
    public ResponseEntity<List<NodeResponse>> getNodesByFarmId(@PathVariable UUID farmId) {
        try {
            List<NodeResponse> nodeResponses = nodeService.getNodesByFarmId(farmId);
            return new ResponseEntity<>(nodeResponses, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error fetching nodes by farm ID: {}", farmId, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
