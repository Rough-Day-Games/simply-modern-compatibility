from typing import Any

from mcresources import ResourceManager

import const

resman = ResourceManager('sm_compat', resource_dir='src/main/resources')


def generate(rm: ResourceManager):
    for rock, rock_data in const.ROCKS.items():
        for ore, ore_data in const.ORES.items():
            if ore_data.graded:
                block = rm.blockstate('sm_compat:ore/small_%s' % ore,
                                      variants={"": four_ways('sm_compat:block/groundcover/%s' % ore)},
                                      use_default_model=False)
                block.with_block_loot('sm_compat:ore/small_%s' % ore)

                rm.item_model('sm_compat:ore/small_%s' % ore)

                for grade in const.ORE_GRADES:
                    block = rm.blockstate(('ore', grade + '_' + ore, rock),
                                          'sm_compat:block/ore/%s_%s/%s' % (grade, ore, rock))

                    if rock == 'claystone' or rock == 'shale':
                        block.with_block_model({
                            'side': 'tfc:block/rock/raw/%s' % rock,
                            'end': 'tfc:block/rock/raw/%s_top' % rock,
                            'overlay': 'sm_compat:block/ore/%s_%s' % (grade, ore),
                            'overlay_end': 'sm_compat:block/ore/%s_%s' % (grade, ore)
                        }, parent='tfc:block/ore_column')
                    else:
                        block.with_block_model({
                            'all': 'tfc:block/rock/raw/%s' % rock,
                            'overlay': 'sm_compat:block/ore/%s_%s' % (grade, ore),
                        }, parent='tfc:block/ore')
                    block.with_item_model()
                    block.with_block_loot('sm_compat:ore/%s_%s' % (grade, ore))
            else:
                block = rm.blockstate(('ore', ore, rock), 'sm_compat:block/ore/%s/%s' % (ore, rock))
                if rock == 'claystone' or rock == 'shale':
                    block.with_block_model({
                        'side': 'tfc:block/rock/raw/%s' % rock,
                        'end': 'tfc:block/rock/raw/%s_top' % rock,
                        'overlay': 'sm_compat:block/ore/%s' % ore,
                        'overlay_end': 'sm_compat:block/ore/%s' % ore,
                    }, parent='tfc:block/ore_column')
                else:
                    block.with_block_model({
                        'all': 'tfc:block/rock/raw/%s' % rock,
                        'overlay': 'sm_compat:block/ore/%s' % ore
                    }, parent='tfc:block/ore')
                block.with_item_model()
                rm.block_loot('sm_compat:ore/%s/%s' % (ore, rock), 'sm_compat:ore/%s' % ore)

    for ore, ore_data in const.ORES.items():
        if ore_data.graded:
            for grade in const.ORE_GRADES:
                rm.item_model('sm_compat:ore/%s_%s' % (grade, ore))
        else:
            rm.item_model('sm_compat:ore/%s' % ore)

        rm.item_model('sm_compat:ore/small_%s' % ore)

    for metal in const.METALS.keys():
        rm.blockstate(('fluid', 'metal', metal)).with_block_model({'particle': 'block/lava_still'}, parent=None).with_lang(const.lang('Molten %s', metal))
        rm.lang('fluid.sm_compat.metal.%s' % metal, const.lang('%s', metal))

        item = rm.custom_item_model(('bucket', 'metal', metal), 'neoforge:fluid_container', {
            'parent': 'neoforge:item/bucket',
            'fluid': 'sm_compat:metal/%s' % metal
        })
        item.with_lang(const.lang('molten %s bucket', metal))


def four_ways(model: str) -> list[dict[str, Any]]:
    return [
        {'model': model, 'y': 90},
        {'model': model},
        {'model': model, 'y': 180},
        {'model': model, 'y': 270}
    ]


generate(resman)
resman.flush()
