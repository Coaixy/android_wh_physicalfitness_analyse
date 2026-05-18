package com.igexin.base.boatman;

import com.igexin.base.api.ShipsManager;
import com.igexin.base.boatman.receive.IBoatResult;
import com.igexin.base.boatman.receive.Site;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class Boater<Bag, V> {
    public abstract String getTag();

    public void postASync(Bag bag, IBoatResult<V> iBoatResult) {
        ShipsManager.get().getShip().a(this, bag, iBoatResult);
    }

    public void postSticky(Bag bag, IBoatResult<V> iBoatResult) {
        b ship = ShipsManager.get().getShip();
        String tag = getTag();
        ship.f5945a.lock();
        try {
            boolean containsKey = ship.b.containsKey(getTag());
            if (!containsKey) {
                if (ship.c.get(tag) == null) {
                    ship.c.put(tag, new ArrayList());
                }
                ship.c.get(tag).add(new a(bag, iBoatResult));
            }
            ship.f5945a.unlock();
            if (containsKey) {
                ship.a(this, bag, iBoatResult);
            }
        } catch (Throwable th) {
            ship.f5945a.unlock();
            throw th;
        }
    }

    public V postSync(Bag bag) {
        Site site = ShipsManager.get().getShip().b.get(getTag());
        if (site == null) {
            return null;
        }
        return (V) site.onArrived(bag);
    }

    public boolean removeSticky(Bag bag) {
        return ShipsManager.get().getShip().a(this, bag);
    }
}
