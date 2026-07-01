package com.devsuperior.movieflix.util;

import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.projections.IdProjection;
import com.devsuperior.movieflix.projections.MovieProjection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Utils {
    public static <ID> List<? extends IdProjection<ID>> replace(List<? extends IdProjection<ID>> ordered,
                                                                List<? extends IdProjection<ID>> unorederd) {

        Map<ID, IdProjection<ID>> map = new HashMap<>();
        for(IdProjection<ID> obj:unorederd){
            map.put(obj.getId(), obj);
        }

        List<IdProjection<ID>> result = new ArrayList<>();
        for(IdProjection<ID> obj: ordered){
            result.add(map.get(obj.getId()));
        }

        return result;
    }

}
